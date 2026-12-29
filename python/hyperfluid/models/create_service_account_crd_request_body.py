# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateServiceAccountCrdRequestBody(BaseModel):
    """The client settings that can be chosen when the service account is created."""

    client_id: str
    """The client id, also the name of the service account:
    lowercase letters, digits and hyphens. Clients usually derive it from
    `display_name` as a slug."""

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET
    """Human-readable name shown in the console; any characters. Defaults to
    `client_id`."""

    enabled: bool | None | Unset = UNSET

    public_client: bool | None | Unset = UNSET

    redirect_uris: list[str] | None | Unset = UNSET

    web_origins: list[str] | None | Unset = UNSET


class _CreateServiceAccountCrdRequestBodyParamRequired(t.TypedDict):
    client_id: str
    """The client id, also the name of the service account:
    lowercase letters, digits and hyphens. Clients usually derive it from
    `display_name` as a slug."""


class CreateServiceAccountCrdRequestBodyParam(
    _CreateServiceAccountCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateServiceAccountCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    display_name: str | None
    """Human-readable name shown in the console; any characters. Defaults to
    `client_id`."""

    enabled: bool | None

    public_client: bool | None

    redirect_uris: list[str] | None

    web_origins: list[str] | None
