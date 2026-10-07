# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AiAgentCapabilityResponse(BaseModel):
    """One capability, as a client lists it."""

    capability: str
    """The word a user and the CLI use for it (`documents`, `platform-ops`), and the
    value to send as `speciality` when creating it. Named for what a user is
    choosing rather than for the CR field it lands in."""

    default_enabled: bool
    """Whether a client should offer it pre-selected: an agent with no capability
    registers no dispatch tool and can answer nothing at all."""

    description: str
    """One line for a client with no copy of its own. English: a client that
    translates its own copy (the console) uses that instead."""

    name: str
    """What the capability is called, and what a correspondent sees when it answers
    their mail (#3479). Not translated, on purpose — a name that changed with the
    locale of whoever created the agent would make that attribution unstable."""

    needs_data_source: bool
    """Whether this capability answers from a data source, so a client knows to ask
    for one. A `documents` capability created without a dock says "I could not
    find anything", which is indistinguishable from an empty corpus."""

    preamble: str
    """The instructions this capability runs with, before the user's own mission is
    layered on top. Read-only, and returned for transparency rather than for a
    client to echo: `create` composes it, and a caller that sends its own is
    taken at its word — which is how the two would drift apart."""

    tools: list[str]
    """The commands and tools this capability is given. Informational — `create`
    fills it in — but worth showing: it is the difference between what two
    capabilities can actually do."""
