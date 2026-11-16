# this file is @generated
import typing as t

from ..serialization import StrEnum


class MatrixPresetDto(StrEnum):
    """`tchap` (hosts derived from the MXID; decrypted messages stay in the cluster
    unless `allow_external_inference`) or `generic` (any homeserver: `homeserver_url`
    and an allowlist are required)."""

    TCHAP = "tchap"
    GENERIC = "generic"


MatrixPresetDtoLiteral: t.TypeAlias = t.Literal["tchap", "generic"]
"""The values of :class:`MatrixPresetDto`, which arguments take as plain strings too."""
