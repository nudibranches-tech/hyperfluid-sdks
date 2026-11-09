# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_link_port import ServiceLinkPort, ServiceLinkPortParam
    from .service_ref import ServiceRef, ServiceRefParam


@dataclasses.dataclass(kw_only=True)
class CreateServiceLinkRequestBody(BaseModel):
    """The `CreateServiceLinkRequestBody` object."""

    consumer: ServiceRef | ServiceRefParam

    target: ServiceRef | ServiceRefParam

    target_ports: t.Sequence[ServiceLinkPort | ServiceLinkPortParam] | None = None
    """Specific target ports to open. Empty ⇒ the operator resolves the default
    (a ContainerApp's primary port, or a fixed-port kind's known port)."""


class _CreateServiceLinkRequestBodyParamRequired(t.TypedDict):
    consumer: ServiceRef | ServiceRefParam

    target: ServiceRef | ServiceRefParam


class CreateServiceLinkRequestBodyParam(
    _CreateServiceLinkRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateServiceLinkRequestBody` as a dict, keyed by its JSON names: methods take either."""

    target_ports: t.Sequence[ServiceLinkPort | ServiceLinkPortParam]
    """Specific target ports to open. Empty ⇒ the operator resolves the default
    (a ContainerApp's primary port, or a fixed-port kind's known port)."""
