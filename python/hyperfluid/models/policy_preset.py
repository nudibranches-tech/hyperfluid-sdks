# this file is @generated
import typing as t

from ..serialization import StrEnum


class PolicyPreset(StrEnum):
    """A named, one-click permission policy. `Default` mirrors the workstation's
    provisioned policy (write-class → ask, read-class → allow); `AllowAll` is the
    live equivalent of `WS_OPENCODE_AUTOAPPROVE` (skip every prompt); `ReadOnly`
    denies all write-class tools while keeping reads silent. `Custom` is reported
    (never sent) when the live per-tool policy matches none of the presets."""

    DEFAULT = "default"
    ALLOW_ALL = "allow_all"
    READ_ONLY = "read_only"
    CUSTOM = "custom"


PolicyPresetLiteral: t.TypeAlias = t.Literal[
    "default", "allow_all", "read_only", "custom"
]
"""The values of :class:`PolicyPreset`, which arguments take as plain strings too."""
