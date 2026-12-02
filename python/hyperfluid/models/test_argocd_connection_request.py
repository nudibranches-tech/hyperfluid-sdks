# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class TestArgocdConnectionRequest(BaseModel):
    """A connection to test. Empty: the stored connection. Otherwise the fields
    given replace the stored ones; the stored token is used only when the
    address, root path and CA are those it was saved for."""

    ca_pem: str | None | Unset = UNSET

    destination_server: str | None | Unset = UNSET

    project: str | None | Unset = UNSET

    token: str | None | Unset = UNSET

    url: str | None | Unset = UNSET


class TestArgocdConnectionRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`TestArgocdConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    ca_pem: str | None

    destination_server: str | None

    project: str | None

    token: str | None

    url: str | None
