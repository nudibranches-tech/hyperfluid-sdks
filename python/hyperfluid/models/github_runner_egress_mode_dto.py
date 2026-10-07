# this file is @generated
import typing as t

from ..serialization import StrEnum


class GithubRunnerEgressModeDto(StrEnum):
    """How the pool's `CiliumNetworkPolicy` treats egress the built-in preset and
    the allow-list do not cover."""

    ALLOWLIST = "allowlist"
    UNRESTRICTED = "unrestricted"


GithubRunnerEgressModeDtoLiteral: t.TypeAlias = t.Literal["allowlist", "unrestricted"]
"""The values of :class:`GithubRunnerEgressModeDto`, which arguments take as plain strings too."""
