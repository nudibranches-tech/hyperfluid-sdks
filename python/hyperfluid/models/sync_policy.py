# this file is @generated
import typing as t

from ..serialization import StrEnum


class SyncPolicy(StrEnum):
    """Whether a check rolls a changed entry out on its own (Argo CD's automated
    vs manual sync). Absent means `auto`."""

    AUTO = "auto"
    MANUAL = "manual"


SyncPolicyLiteral: t.TypeAlias = t.Literal["auto", "manual"]
"""The values of :class:`SyncPolicy`, which arguments take as plain strings too."""
