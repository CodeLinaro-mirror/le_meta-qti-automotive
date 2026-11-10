#!/bin/sh
# Copyright (c) Qualcomm Technologies, Inc. and/or its subsidiaries.
# SPDX-License-Identifier: BSD-3-Clause-Clear
#
# systemd environment generator. Export platform variables into the service
# manager's environment block, so that units can use
# ConditionEnvironment=[!]<VAR>=<value> to decide on their own whether to run.
#
#   PLATFORM_SOC=<SoC>              from /sys/devices/soc0/soc_id
#   PLATFORM_PRODCONFIG=<prodconfig> from the prodconfig kernel cmdline
#
# A variable is not exported when its value cannot be determined.

SOC_ID_FILE="/sys/devices/soc0/soc_id"

SOC_ID="$(cat "$SOC_ID_FILE" 2>/dev/null | sed 's/^0\+//')"

case "$SOC_ID" in
    690)
        SOC_NAME="NORD"
        ;;
    742)
        SOC_NAME="SECA"
        ;;
    798)
        SOC_NAME="IQ10"
        ;;
    *)
        SOC_NAME=""
        ;;
esac

[ -n "$SOC_NAME" ] && echo "PLATFORM_SOC=$SOC_NAME"

PRODCONFIG=""
for arg in $(cat /proc/cmdline); do
    case "$arg" in
        prodconfig=*)
            PRODCONFIG="${arg#prodconfig=}"
            ;;
    esac
done

[ -n "$PRODCONFIG" ] && echo "PLATFORM_PRODCONFIG=$PRODCONFIG"

exit 0
