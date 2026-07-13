import pandas as pd
import smtplib
from email.mime.text import MIMEText
from email.mime.multipart import MIMEMultipart
from email.mime.image import MIMEImage
from email.mime.base import MIMEBase
from email import encoders
import os
import sys
import logging
import base64
from typing import List, Dict, Any

# Set up logging
logging.basicConfig(
    level=logging.INFO,
    format='%(asctime)s - %(levelname)s - %(message)s',
    handlers=[
        logging.FileHandler("email_sender.log"),
        logging.StreamHandler(sys.stdout)
    ]
)
logger = logging.getLogger(__name__)

class ExcelEmailSender:
    def __init__(self, excel_path: str, smtp_server: str, smtp_port: int, 
                 sender_email: str, password: str, logo_path: str = None, attachments_folder: str = None):
        """
        Initialize the email sender with configuration parameters
        
        Args:
            excel_path: Path to the Excel file containing recipient data
            smtp_server: SMTP server address (e.g., smtp.gmail.com)
            smtp_port: SMTP server port (e.g., 587 for TLS)
            sender_email: Email address of the sender
            password: Password or app password for the sender's email
            logo_path: Path to the logo image file for email footer
            attachments_folder: Path to folder containing files to attach
        """
        self.excel_path = excel_path
        self.smtp_server = smtp_server
        self.smtp_port = smtp_port
        self.sender_email = sender_email
        self.password = password
        self.logo_path = logo_path
        self.attachments_folder = attachments_folder
        
    def read_excel_data(self) -> List[Dict[str, Any]]:
        """
        Read recipient data from Excel file
        
        Returns:
            List of dictionaries containing recipient information
        """
        try:
            if not os.path.exists(self.excel_path):
                raise FileNotFoundError(f"Excel file not found: {self.excel_path}")
                
            # Read Excel file
            df = pd.read_excel(self.excel_path)
            
            # Validate required columns
            required_columns = ['Email Adres']
            missing_columns = [col for col in required_columns if col not in df.columns]
            if missing_columns:
                raise ValueError(f"Missing required columns in Excel: {missing_columns}")
            
            # Convert DataFrame to list of dictionaries
            recipients = df.to_dict('records')
            logger.info(f"Successfully read {len(recipients)} recipients from Excel")
            return recipients
            
        except Exception as e:
            logger.error(f"Error reading Excel file: {str(e)}")
            raise
    
    def send_emails(self, subject: str, message_template: str) -> None:
        """
        Send emails to all recipients in the Excel file
        
        Args:
            subject: Email subject line
            message_template: Email body template (can include placeholders like {name})
        """
        try:
            recipients = self.read_excel_data()
            
            # Connect to SMTP server
            server = smtplib.SMTP(self.smtp_server, self.smtp_port)
            server.starttls()  # Secure the connection
            server.login(self.sender_email, self.password)
            
            successful = 0
            failed = 0
            
            for recipient in recipients:
                try:
                    # Create personalized message
                    personalized_message = message_template
                    
                    # Replace placeholders with recipient data if available
                    for key, value in recipient.items():
                        placeholder = "{" + key + "}"
                        if placeholder in personalized_message:
                            personalized_message = personalized_message.replace(placeholder, str(value))
                    
                    # Create email with HTML support
                    msg = MIMEMultipart('related')
                    msg['From'] = self.sender_email
                    msg['To'] = recipient['Email Adres']
                    msg['Subject'] = subject
                    
                    # Create HTML version with professional layout
                    html_content = f"""
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    </head>
                    <body style="margin: 0; padding: 0; font-family: Arial, Helvetica, sans-serif; background-color: #f5f5f5;">
                        <table width="100%" cellpadding="0" cellspacing="0" style="background-color: #f5f5f5; padding: 20px 0;">
                            <tr>
                                <td align="center">
                                    <table width="600" cellpadding="0" cellspacing="0" style="background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 8px rgba(0,0,0,0.1);">
                                        <!-- Header with Logo -->
                                        <tr>
                                            <td style="background-color: #003366; padding: 25px; text-align: center;">
                                                <img src="cid:logo" alt="Logo" style="max-width: 180px; height: auto;">
                                            </td>
                                        </tr>
                                        
                                        <!-- Main Content -->
                                        <tr>
                                            <td style="padding: 40px 30px;">
                                                <p style="color: #333333; font-size: 16px; line-height: 1.6; margin: 0 0 20px 0;">
                                                    {personalized_message.replace(chr(10), '<br>')}
                                                </p>
                                            </td>
                                        </tr>
                                        
                                        <!-- Divider -->
                                        <tr>
                                            <td style="padding: 0 30px;">
                                                <hr style="border: none; border-top: 1px solid #e0e0e0; margin: 0;">
                                            </td>
                                        </tr>
                                        
                                        <!-- Contact Section -->
                                        <tr>
                                            <td style="padding: 30px;">
                                                <p style="color: #333333; font-size: 14px; margin: 0 0 15px 0;"><strong>Heeft u nog vragen?</strong></p>
                                                <table width="100%" cellpadding="0" cellspacing="0">
                                                    <tr>
                                                        <td width="50%" style="vertical-align: top; padding-right: 15px;">
                                                            <p style="color: #666666; font-size: 13px; margin: 0 0 5px 0;"><strong>Contact</strong></p>
                                                            <p style="color: #666666; font-size: 13px; margin: 0;">info@yourcompany.nl</p>
                                                            <p style="color: #666666; font-size: 13px; margin: 0;">088 - 123 45 67</p>
                                                        </td>
                                                        <td width="50%" style="vertical-align: top;">
                                                            <p style="color: #666666; font-size: 13px; margin: 0 0 5px 0;"><strong>Bezoekadres</strong></p>
                                                            <p style="color: #666666; font-size: 13px; margin: 0;">Straatnaam 123</p>
                                                            <p style="color: #666666; font-size: 13px; margin: 0;">Utrecht</p>
                                                        </td>
                                                    </tr>
                                                </table>
                                            </td>
                                        </tr>
                                        
                                        <!-- Footer with Social Icons -->
                                        <tr>
                                            <td style="background-color: #003366; padding: 25px; text-align: center;">
                                                <!-- Social Media Icons -->
                                                <table cellpadding="0" cellspacing="0" style="margin: 0 auto 15px auto;">
                                                    <tr>
                                                        <td style="padding: 0 8px;">
                                                            <a href="https://facebook.com/yourpage" style="text-decoration: none;">
                                                                <img src="https://cdn-icons-png.flaticon.com/32/733/733547.png" alt="Facebook" width="32" height="32" style="display: block;">
                                                            </a>
                                                        </td>
                                                        <td style="padding: 0 8px;">
                                                            <a href="https://instagram.com/yourpage" style="text-decoration: none;">
                                                                <img src="https://cdn-icons-png.flaticon.com/32/2111/2111463.png" alt="Instagram" width="32" height="32" style="display: block;">
                                                            </a>
                                                        </td>
                                                        <td style="padding: 0 8px;">
                                                            <a href="https://linkedin.com/company/yourpage" style="text-decoration: none;">
                                                                <img src="https://cdn-icons-png.flaticon.com/32/3536/3536505.png" alt="LinkedIn" width="32" height="32" style="display: block;">
                                                            </a>
                                                        </td>
                                                    </tr>
                                                </table>
                                                <p style="color: #ffffff; font-size: 12px; margin: 0;">&copy; 2026 Your Company. Alle rechten voorbehouden.</p>
                                            </td>
                                        </tr>
                                        
                                        <!-- Disclaimer -->
                                        <tr>
                                            <td style="background-color: #f8f8f8; padding: 20px 30px;">
                                                <p style="color: #999999; font-size: 11px; line-height: 1.5; margin: 0; text-align: center;">
                                                    Deze e-mail is automatisch aangemaakt. U kunt deze e-mail niet beantwoorden.<br>
                                                    Deze e-mail is vertrouwelijk en enkel bestemd voor de geadresseerde. Als u deze e-mail onterecht heeft ontvangen, verzoeken wij u dit aan ons te melden en de e-mail plus eventuele bijlagen weg te gooien.
                                                </p>
                                            </td>
                                        </tr>
                                    </table>
                                </td>
                            </tr>
                        </table>
                    </body>
                    </html>
                    """
                    
                    # Attach HTML content
                    msg.attach(MIMEText(html_content, 'html'))
                    
                    # Attach logo image if provided
                    if self.logo_path and os.path.exists(self.logo_path):
                        with open(self.logo_path, 'rb') as img_file:
                            img = MIMEImage(img_file.read())
                            img.add_header('Content-ID', '<logo>')
                            img.add_header('Content-Disposition', 'inline', filename=os.path.basename(self.logo_path))
                            msg.attach(img)
                    
                    # Attach files from attachments folder if provided and not empty
                    if self.attachments_folder and os.path.exists(self.attachments_folder):
                        attachment_files = [f for f in os.listdir(self.attachments_folder) 
                                          if os.path.isfile(os.path.join(self.attachments_folder, f))]
                        for filename in attachment_files:
                            filepath = os.path.join(self.attachments_folder, filename)
                            with open(filepath, 'rb') as attachment:
                                part = MIMEBase('application', 'octet-stream')
                                part.set_payload(attachment.read())
                                encoders.encode_base64(part)
                                part.add_header('Content-Disposition', f'attachment; filename="{filename}"')
                                msg.attach(part)
                        if attachment_files:
                            logger.info(f"Attached {len(attachment_files)} file(s) to email")
                    
                    # Send email
                    server.send_message(msg)
                    logger.info(f"Email sent successfully to {recipient['Email Adres']}")
                    successful += 1
                    
                except Exception as e:
                    logger.error(f"Failed to send email to {recipient.get('Email Adres', 'unknown')}: {str(e)}")
                    failed += 1
            
            # Close the connection
            server.quit()
            logger.info(f"Email sending complete. Successful: {successful}, Failed: {failed}")
            
        except Exception as e:
            logger.error(f"Error in send_emails: {str(e)}")
            raise

def main():
    """Main function to run the application"""
    try:
        # Configuration (you can move these to a config file or environment variables)
        excel_path = "Event Registration (Responses).xlsx"
        smtp_server = "smtp.gmail.com"  # Change as needed
        smtp_port = 587  # Change as needed
        sender_email = "mohammad.ali.shikhi.55@gmail.com"  # Change this
        password = "snjpisvylwundyqg"  # App password for Gmail
        
        # Logo path
        logo_path = "logo.jpg"  # Path to your logo image
        
        # Attachments folder (files in this folder will be attached to emails)
        attachments_folder = "attachments"  # Path to attachments folder
        
        # Email content
        subject = "Bevestiging van uw registratie - Evenement 2026"
        message_template = """
        Beste {Naam en Achternaam},

        Hartelijk dank voor uw registratie voor ons evenement!

        Wij hebben uw aanmelding in goede orde ontvangen. Hieronder vindt u uw registratiegegevens:

        • Naam: {Naam en Achternaam}
        • Telefoonnummer: {Telefoonnummer}
        • Woonplaats: {Woonplaats}
        • E-mail: {Email Adres}

        Wat kunt u verwachten?
        ─────────────────────
        Binnenkort ontvangt u meer informatie over het programma, de locatie en praktische details. Houd uw inbox in de gaten!

        Mocht u vragen hebben of uw gegevens willen wijzigen, neem dan gerust contact met ons op.

        Wij kijken ernaar uit u te mogen verwelkomen!

        Met vriendelijke groet,
        Het Organisatieteam
        """
        
        # Initialize and run the email sender
        email_sender = ExcelEmailSender(excel_path, smtp_server, smtp_port, sender_email, password, logo_path, attachments_folder)
        email_sender.send_emails(subject, message_template)
        
        print("Emails sent successfully! Check the log file for details.")
        
    except Exception as e:
        logger.error(f"Application error: {str(e)}")
        print(f"An error occurred: {str(e)}")
        print("Check the log file for more details.")

if __name__ == "__main__":
    main()