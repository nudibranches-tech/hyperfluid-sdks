# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .app_instance_custom_domain import (
        AppInstanceCustomDomain,
        AppInstanceCustomDomainParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateAppInstanceCrdRequestBody(BaseModel):
    """The `CreateAppInstanceCrdRequestBody` object."""

    slug: str
    """DNS-1123 slug — also the CRD object name in the org namespace, and the
    initial display name (override later via `PATCH .../app-instances/{slug}`)."""

    template_name: str
    """Name of the `AppTemplate` to instantiate."""

    template_version: str
    """Semver version declared in `AppTemplate.spec.metadata.version`."""

    custom_domains: (
        t.Sequence[AppInstanceCustomDomain | AppInstanceCustomDomainParam] | None
    ) = None
    """Custom domains to attach at install time, each to the template's public
    ContainerApp (a `ContainerApp` component declaring `network.host`) it
    names. Optional, at most 8.

    An initial value: the operator adds them once, after which each app's
    Network tab owns its list. Each must be covered by a verified domain
    (Organization → Domains) and not be used by another app, exactly as on
    the Network tab."""

    parameters: t.Any = None
    """Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`.
    Validation against the declared parameter schema happens in the operator."""


class _CreateAppInstanceCrdRequestBodyParamRequired(t.TypedDict):
    slug: str
    """DNS-1123 slug — also the CRD object name in the org namespace, and the
    initial display name (override later via `PATCH .../app-instances/{slug}`)."""

    template_name: str
    """Name of the `AppTemplate` to instantiate."""

    template_version: str
    """Semver version declared in `AppTemplate.spec.metadata.version`."""


class CreateAppInstanceCrdRequestBodyParam(
    _CreateAppInstanceCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateAppInstanceCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    custom_domains: t.Sequence[AppInstanceCustomDomain | AppInstanceCustomDomainParam]
    """Custom domains to attach at install time, each to the template's public
    ContainerApp (a `ContainerApp` component declaring `network.host`) it
    names. Optional, at most 8.

    An initial value: the operator adds them once, after which each app's
    Network tab owns its list. Each must be covered by a verified domain
    (Organization → Domains) and not be used by another app, exactly as on
    the Network tab."""

    parameters: t.Any
    """Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`.
    Validation against the declared parameter schema happens in the operator."""
