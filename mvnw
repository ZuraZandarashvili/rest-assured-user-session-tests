#!/usr/bin/env sh
set -e

MAVEN_VERSION="3.9.15"
MAVEN_DIST_URL="https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/${MAVEN_VERSION}/apache-maven-${MAVEN_VERSION}-bin.zip"
MAVEN_WRAPPER_DIR="${HOME}/.m2/wrapper/dists/apache-maven-${MAVEN_VERSION}"
MAVEN_HOME="${MAVEN_WRAPPER_DIR}/apache-maven-${MAVEN_VERSION}"
MAVEN_CMD="${MAVEN_HOME}/bin/mvn"
MAVEN_ZIP="${MAVEN_WRAPPER_DIR}/apache-maven-${MAVEN_VERSION}-bin.zip"

if [ ! -x "${MAVEN_CMD}" ]; then
  echo "Downloading Apache Maven ${MAVEN_VERSION}..."
  mkdir -p "${MAVEN_WRAPPER_DIR}"
  if command -v curl >/dev/null 2>&1; then
    curl -fsSL "${MAVEN_DIST_URL}" -o "${MAVEN_ZIP}"
  elif command -v wget >/dev/null 2>&1; then
    wget -q "${MAVEN_DIST_URL}" -O "${MAVEN_ZIP}"
  else
    echo "curl or wget is required to download Maven." >&2
    exit 1
  fi
  unzip -q -o "${MAVEN_ZIP}" -d "${MAVEN_WRAPPER_DIR}"
fi

exec "${MAVEN_CMD}" "$@"
