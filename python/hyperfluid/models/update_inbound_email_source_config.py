# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .update_inbound_email_source_config_imap_variant import (
    UpdateInboundEmailSourceConfigImapVariant,
    UpdateInboundEmailSourceConfigImapVariantParam,
)

UpdateInboundEmailSourceConfig: t.TypeAlias = t.Annotated[
    UpdateInboundEmailSourceConfigImapVariant | UnknownVariant,
    Discriminator(
        "transport",
        {
            "imap": UpdateInboundEmailSourceConfigImapVariant,
        },
    ),
]
"""[`InboundEmailSourceConfig`] for an edit.

Told apart by `transport`; a variant this SDK version does not know is an `UnknownVariant`."""

UpdateInboundEmailSourceConfigParam: t.TypeAlias = (
    UpdateInboundEmailSourceConfigImapVariantParam
)
"""The JSON of a :data:`UpdateInboundEmailSourceConfig` variant as a dict, its `transport` naming it: methods take either."""
