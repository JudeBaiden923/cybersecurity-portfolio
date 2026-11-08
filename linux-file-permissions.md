# File Permissions in Linux

## Project Description

In this project, I used Linux commands to review and update file permissions for a research team. My goal was to make sure only authorized users could access or modify certain files and directories. I used ls -la and chmod to identify and correct permissions that could create security risks.

## Check File and Directory Details

Command: ls -la /home/researcher2/projects

I used ls -la to display files and directories, including hidden files, and view their permissions. The -l option provides a detailed listing, while -a includes hidden entries that begin with a period. The output helps identify permissions assigned to the owner, group, and others.

## Describe the Permissions String

Example: -rw-rw-r--

Linux displays permissions using a 10-character string. The first character identifies the type of entry: - for a regular file or d for a directory. The next three characters (rw-) are the owner permissions, the following three (rw-) are the group permissions, and the final three (r--) are permissions for others. The letters r, w, and x mean read, write, and execute; a dash means the permission is absent.

## Change File Permissions

Commands:
chmod o-w project_k.txt
ls -la project_k.txt

The organization does not allow others to write to files. The chmod command modifies permissions; o means others, and -w removes their write permission. A successful chmod command usually has no output, so I used ls -la to verify the change.

## Change File Permissions on a Hidden File

Commands:
chmod u-w,g-w,o-rwx .project_x.txt
chmod u+r,g+r .project_x.txt
ls -la .project_x.txt

The archived file .project_x.txt is hidden because its name begins with a period. I removed write permission from the owner and group, removed all permissions for others, and ensured that the owner and group could read the file. The expected permission string is -r--r----- (assuming no execute permissions were present).

## Change Directory Permissions

Commands:
chmod go-rwx drafts
ls -ld drafts

Only researcher2 should be able to access the drafts directory. The command chmod go-rwx drafts removes read, write, and execute permissions from the group and others. For a directory, execute permission controls whether a user can traverse it. I used ls -ld to view the directory permissions without listing its contents.

## Summary

I used Linux commands to inspect file and directory permissions and remove access that was not authorized. I also updated a hidden archived file and restricted the drafts directory to its owner. This project showed how proper file permissions help protect sensitive research information.

Note: Verify the filenames, starting permissions, and final command output against your completed lab before submitting.
