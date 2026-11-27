#!/bin/bash
cd "$(dirname "$0")"

# Tim javac (ho tro ca truong hop cai Java bang Homebrew)
JAVAC="javac"
JAVA="java"

# Uu tien Java dang co trong PATH, neu khong chay duoc thi tim JDK cua Homebrew
if javac -version >/dev/null 2>&1; then
    JAVAC="javac"
    JAVA="java"
elif [ -x "/opt/homebrew/opt/openjdk/bin/javac" ]; then
    JAVAC="/opt/homebrew/opt/openjdk/bin/javac"
    JAVA="/opt/homebrew/opt/openjdk/bin/java"
elif [ -x "/usr/local/opt/openjdk/bin/javac" ]; then
    JAVAC="/usr/local/opt/openjdk/bin/javac"
    JAVA="/usr/local/opt/openjdk/bin/java"
else
    echo "Chua tim thay Java. Hay cai JDK truoc (vi du: brew install openjdk)."
    exit 1
fi

mkdir -p bin
"$JAVAC" -encoding UTF-8 -d bin src/*.java
if [ $? -ne 0 ]; then
    echo "Bien dich bi loi!"
    exit 1
fi

"$JAVA" -Dfile.encoding=UTF-8 -cp bin Main
