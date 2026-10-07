# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .inbound_email_source_config_imap_variant import (
    InboundEmailSourceConfigImapVariant,
)

InboundEmailSourceConfig: t.TypeAlias = t.Annotated[
    InboundEmailSourceConfigImapVariant | UnknownVariant,
    Discriminator(
        "transport",
        {
            "imap": InboundEmailSourceConfigImapVariant,
        },
    ),
]
"""Transport-agnostic inbound email source configuration.
The transport variant determines how emails are physically received.

Told apart by `transport`; a variant this SDK version does not know is an `UnknownVariant`."""
