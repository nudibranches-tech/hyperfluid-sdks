# this file is @generated
import typing as t

from ..serialization import StrEnum


class ApprovalKind(StrEnum):
    """How an approval counts. A kind that escalates collects `Endorse` rows: the
    organization vouches for the request and the platform decides."""

    APPROVE = "approve"
    ENDORSE = "endorse"


ApprovalKindLiteral: t.TypeAlias = t.Literal["approve", "endorse"]
"""The values of :class:`ApprovalKind`, which arguments take as plain strings too."""
