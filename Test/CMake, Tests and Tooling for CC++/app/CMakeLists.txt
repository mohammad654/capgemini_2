
# add_executable(Executable main.cc)
# target_link_libraries( Executable PUBLIC Library)


set(EXE_SOURCES "main.cc")
add_executable(${EXECUTABLE_NAME} ${EXE_SOURCES})
target_link_libraries( ${EXECUTABLE_NAME} PUBLIC ${LIBRARY_NAEM})
