# this file is @generated
import typing as t

from ..serialization import StrEnum


class RateAxis(StrEnum):
    """One of the two rate axes of a key: requests per minute or tokens per
    minute. A request for a higher limit names exactly one."""

    RPM = "rpm"
    TPM = "tpm"


RateAxisLiteral: t.TypeAlias = t.Literal["rpm", "tpm"]
"""The values of :class:`RateAxis`, which arguments take as plain strings too."""
