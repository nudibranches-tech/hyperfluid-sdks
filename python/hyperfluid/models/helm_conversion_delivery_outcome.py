# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionDeliveryOutcome(StrEnum):
    """The values of `HelmConversionDeliveryOutcome`; others are kept as received."""

    OPENED = "opened"
    EXISTING = "existing"
    SKIPPED = "skipped"
    FAILED = "failed"


HelmConversionDeliveryOutcomeLiteral: t.TypeAlias = t.Literal[
    "opened", "existing", "skipped", "failed"
]
"""The values of :class:`HelmConversionDeliveryOutcome`, which arguments take as plain strings too."""
