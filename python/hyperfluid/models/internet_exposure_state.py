# this file is @generated
import typing as t

from ..serialization import StrEnum


class InternetExposureState(StrEnum):
    """Where a Data Dock's Trino stands between the exposure its spec asks for and
    the one the operator has actually enforced.

    The distinction is the whole point: the Trino strategy provisions a Keycloak
    service account, writes to the secret store, calls the console API three
    times and applies the OPA/coordinator/worker objects BEFORE it reaches the
    ingress-prune step, and the status is only written once the whole pass
    succeeds — so a spec that says "private" can sit in front of a live public
    Ingress indefinitely if any of that fails. A reader
    that only looks at the spec would announce a security posture nobody has
    verified."""

    EXPOSED = "exposed"
    PRIVATE = "private"
    PUBLISHING = "publishing"
    REMOVING = "removing"


InternetExposureStateLiteral: t.TypeAlias = t.Literal[
    "exposed", "private", "publishing", "removing"
]
"""The values of :class:`InternetExposureState`, which arguments take as plain strings too."""
