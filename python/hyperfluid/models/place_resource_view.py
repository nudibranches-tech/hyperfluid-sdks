# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .place_model_view import PlaceModelView


@dataclasses.dataclass(kw_only=True)
class PlaceResourceView(BaseModel):
    """An infrastructure resource of a place, from the ledger (a Postgres cluster or user, a bucket,
    a secret). A Preview lists the secrets of every Preview of the product, which it shares."""

    key: str
    """The plan key: the resource id, or `<id>/user`."""

    kind: str
    """`postgres`, `postgres_user`, `bucket`, `secret`, `model_key`."""

    name: str
    """The platform's name of it (a secret's: `ygg/<product>/<prod|stg|preview>/<resource id>`)."""

    state: str
    """`provisioning`, `ready`, `failed`, `retained`, `deleting`, or `awaiting_value`: a secret
    that holds no value yet (the apps that read it wait; set it with `PUT …/secrets/{key}`)."""

    attached: bool | None = None
    """An organization resource the Spec attached (`existing`): Yggdrasil never deletes it."""

    detached_at: datetime | None = None
    """Since when it outlives its place: a decommissioned Staging or Production keeps it until
    "Delete data"."""

    model: PlaceModelView | None = None

    platform_id: str | None = None
