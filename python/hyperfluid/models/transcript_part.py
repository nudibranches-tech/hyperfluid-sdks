# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .transcript_part_command_variant import TranscriptPartCommandVariant
from .transcript_part_edit_variant import TranscriptPartEditVariant
from .transcript_part_message_variant import TranscriptPartMessageVariant
from .transcript_part_omitted_variant import TranscriptPartOmittedVariant

TranscriptPart: t.TypeAlias = t.Annotated[
    TranscriptPartMessageVariant
    | TranscriptPartCommandVariant
    | TranscriptPartEditVariant
    | TranscriptPartOmittedVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "message": TranscriptPartMessageVariant,
            "command": TranscriptPartCommandVariant,
            "edit": TranscriptPartEditVariant,
            "omitted": TranscriptPartOmittedVariant,
        },
    ),
]
"""One piece of what the Builder did, in order.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
