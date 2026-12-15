# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_pool_spec import UserPoolSpec, UserPoolSpecParam


@dataclasses.dataclass(kw_only=True)
class CreateUserPoolRequest(BaseModel):
    """The `CreateUserPoolRequest` object."""

    name: str
    """Kubernetes name of the pool: lowercase letters, digits and dashes, at most 40."""

    spec: UserPoolSpec | UserPoolSpecParam


class CreateUserPoolRequestParam(t.TypedDict):
    """The JSON of :class:`CreateUserPoolRequest` as a dict, keyed by its JSON names: methods take either."""

    name: str
    """Kubernetes name of the pool: lowercase letters, digits and dashes, at most 40."""

    spec: UserPoolSpec | UserPoolSpecParam
