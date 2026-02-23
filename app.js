const password = "12345";

function runCommand(input) {
    const { exec } = require('child_process');
    exec("ls " + input, (err, stdout) => {
        console.log(stdout);
    });
}

runCommand(process.argv[2]);