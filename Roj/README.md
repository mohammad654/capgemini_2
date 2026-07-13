# Email Sender Application

A professional email sender that reads recipients from an Excel file and sends personalized HTML emails with logo, social media links, and attachments.

## Installation

```bash
pip install pandas openpyxl
```

## Project Structure

```
Roj/
├── app.py                              # Main application
├── Event Registration (Responses).xlsx # Excel file with recipients
├── logo.jpg                            # Logo image for email header
├── attachments/                        # Folder for email attachments
│   └── (place files here to attach)
├── email_sender.log                    # Log file (auto-generated)
└── README.md                             # This file
```

## Configuration

Edit the following settings in `app.py` (in the `main()` function):

### 1. SMTP Settings
```python
smtp_server = "smtp.gmail.com"      # Your email provider's SMTP server
smtp_port = 587                      # SMTP port (587 for TLS)
sender_email = "your_email@gmail.com"
password = "your_app_password"       # Use App Password for Gmail
```

### 2. Excel File
```python
excel_path = "Event Registration (Responses).xlsx"
```

**Required column in Excel:**
- `Email Adres` - Recipient email addresses

**Optional columns (for personalization):**
- `Naam en Achternaam` - Recipient name
- Any other columns can be used as placeholders

### 3. Logo
```python
logo_path = "logo.jpg"  # Path to your logo image
```

### 4. Attachments
```python
attachments_folder = "attachments"  # Files in this folder will be attached
```

### 5. Email Content
```python
subject = "Important Announcement"
message_template = """
Hello {Naam en Achternaam},

This is an automated email sent to {Email Adres}.

Best regards,
Your Name
"""
```

Use `{column_name}` to insert data from Excel columns.

## Gmail App Password Setup

Gmail requires an App Password when 2-Step Verification is enabled:

1. Go to [https://myaccount.google.com/apppasswords](https://myaccount.google.com/apppasswords)
2. Sign in to your Google account
3. Select **"Mail"** as the app
4. Select **"Windows Computer"** as the device
5. Click **Generate**
6. Copy the 16-character password (use without spaces)

## Usage

1. **Prepare your Excel file** with recipient data (must have `Email Adres` column)

2. **Add your logo** as `logo.jpg` in the project folder

3. **Add attachments** (optional) - place files in the `attachments/` folder

4. **Configure settings** in `app.py`

5. **Run the application:**
```bash
python app.py
```

## Email Features

- ✅ Professional HTML layout
- ✅ Logo in header
- ✅ Personalized content from Excel data
- ✅ Contact information section
- ✅ Social media icons (Facebook, Instagram, LinkedIn)
- ✅ Professional footer with disclaimer
- ✅ File attachments support
- ✅ Logging to file and console

## Customization

### Change Colors
Edit the `html_content` in `app.py`:
- Header/Footer: `background-color: #003366` (dark blue)
- Change to your brand color

### Social Media Links
Update the URLs in the footer section:
```python
<a href="https://facebook.com/yourpage">
<a href="https://instagram.com/yourpage">
<a href="https://linkedin.com/company/yourpage">
```

### Contact Information
Edit the Contact Section in `html_content`:
```python
<p>info@yourcompany.nl</p>
<p>088 - 123 45 67</p>
```

## Logs

Check `email_sender.log` for:
- Successful sends
- Failed sends with error details
- Number of recipients processed

## Troubleshooting

| Error | Solution |
|-------|----------|
| `Excel file not found` | Check the `excel_path` in app.py |
| `Missing required columns` | Ensure Excel has `Email Adres` column |
| `Application-specific password required` | Use Gmail App Password, not regular password |
| `Authentication failed` | Verify email and app password are correct |

## License

MIT License