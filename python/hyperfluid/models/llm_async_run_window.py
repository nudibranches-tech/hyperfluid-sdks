# this file is @generated
import typing as t

from ..serialization import StrEnum


class LlmAsyncRunWindow(StrEnum):
    """When a job's items may run: any time, or only inside the off-peak windows (ADR-0084)."""

    ANY = "any"
    OFF_PEAK = "off_peak"


LlmAsyncRunWindowLiteral: t.TypeAlias = t.Literal["any", "off_peak"]
"""The values of :class:`LlmAsyncRunWindow`, which arguments take as plain strings too."""
