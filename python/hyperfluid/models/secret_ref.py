# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecretRef(BaseModel):
    """A Passe-Partout secret, addressed the way the secret store addresses one:
    `organizations/{organization_id}/{secret_id}`."""

    organization_id: UUID

    secret_id: UUID


class SecretRefParam(t.TypedDict):
    """The JSON of :class:`SecretRef` as a dict, keyed by its JSON names: methods take either."""

    organization_id: UUID

    secret_id: UUID
