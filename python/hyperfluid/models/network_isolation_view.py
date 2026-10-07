# this file is @generated
import typing as t

from ..serialization import StrEnum


class NetworkIsolationView(StrEnum):
    """East-west posture of a harbor, surfaced to the UI so the topology page can
    frame ServiceLinks as enforced (`strict`) or additive (`lenient`). Mirrors
    `HarborSpec::network_isolation` on the Harbor CRD."""

    LENIENT = "lenient"
    STRICT = "strict"


NetworkIsolationViewLiteral: t.TypeAlias = t.Literal["lenient", "strict"]
"""The values of :class:`NetworkIsolationView`, which arguments take as plain strings too."""
