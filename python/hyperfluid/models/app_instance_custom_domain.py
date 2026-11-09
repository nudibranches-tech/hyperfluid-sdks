# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AppInstanceCustomDomain(BaseModel):
    """One install-time custom domain and the public app that serves it."""

    component: str
    """Template component name of a public ContainerApp (one declaring
    `network.host`)."""

    fqdn: str
    """FQDN the org has verified, e.g. `git.acme.com`."""


class AppInstanceCustomDomainParam(t.TypedDict):
    """The JSON of :class:`AppInstanceCustomDomain` as a dict, keyed by its JSON names: methods take either."""

    component: str
    """Template component name of a public ContainerApp (one declaring
    `network.host`)."""

    fqdn: str
    """FQDN the org has verified, e.g. `git.acme.com`."""
