# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .call_outcome import CallOutcome
    from .peer_call_direction import PeerCallDirection
    from .peer_call_usage import PeerCallUsage


@dataclasses.dataclass(kw_only=True)
class PeerCallReport(BaseModel):
    """What the gateway reports about one call with a peer."""

    direction: PeerCallDirection

    data_tags: list[str] | None = None

    duration_ms: int | None = None

    jti: str | None = None
    """Id of the signed assertion, the same on both sides."""

    model: str | None = None
    """The model as the assertion names it. Absent on the refusal of one we do
    not lend."""

    organization: str | None = None
    """The organization of *this* installation the call belongs to: the one
    that sent it, or the one that receives the calls of the peer."""

    outcome: CallOutcome | None = None

    peer: str | None = None
    """Federation id of the peer. Absent on a call whose signature was not
    verified: nothing vouches for what it claims."""

    reason: str | None = None
    """A code of ours when the call did not succeed. Never text of the peer."""

    request_bytes: int | None = None
    """Bytes of the signed body."""

    request_id: str | None = None
    """Our own request id. Outbound only: the peer never sends its own."""

    required_certifications: list[str] | None = None

    response_bytes: int | None = None
    """Bytes of the answer that were relayed."""

    site: str | None = None
    """Our own record of the peer (`InferenceSite`)."""

    subject: str | None = None
    """Pseudonym of the tenant the peer calls for. Inbound only."""

    usage: PeerCallUsage | None = None
