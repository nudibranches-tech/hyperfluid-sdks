# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .verdict_evidence_catalogue_sweep_variant import (
    VerdictEvidenceCatalogueSweepVariant,
)
from .verdict_evidence_looping_agent_variant import VerdictEvidenceLoopingAgentVariant

VerdictEvidence: t.TypeAlias = t.Annotated[
    VerdictEvidenceLoopingAgentVariant
    | VerdictEvidenceCatalogueSweepVariant
    | UnknownVariant,
    Discriminator(
        "rule",
        {
            "looping_agent": VerdictEvidenceLoopingAgentVariant,
            "catalogue_sweep": VerdictEvidenceCatalogueSweepVariant,
        },
    ),
]
"""What a detector saw. Counts, the window and query fingerprint hashes only:
never SQL text and never table names.

Told apart by `rule`; a variant this SDK version does not know is an `UnknownVariant`."""
