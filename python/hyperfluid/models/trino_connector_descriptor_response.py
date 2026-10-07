# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_catalog_kind import DataDockCatalogKind


@dataclasses.dataclass(kw_only=True)
class TrinoConnectorDescriptorResponse(BaseModel):
    """One connector the platform can provision from user-supplied credentials."""

    connector_kind: str
    """The Trino connector id — `mysql`, `postgresql`, … Also the `kind`
    string a catalog reports, and the URL segment of its detail page."""

    docs_url: str
    """The documentation page these property names were read off, for the
    Trino version actually deployed."""

    family: str
    """Coarse grouping for the connector picker: `jdbc`, `lakehouse`,
    `nosql`, `streaming`."""

    params_schema: t.Any
    """JSON Schema of the credential bundle, in the shape the console's
    existing schema-driven form renderer consumes: `{properties, required}`
    with `title`, `description`, `default` and `format` per property.

    `format: "password"` marks a value that must be entered masked and
    never rendered back; `format: "textarea"` a multi-line one."""

    supports_managed_credentials: bool
    """Whether this connector can also be backed by a Hyperfluid-managed
    instance instead of user-supplied credentials. True only for
    `postgresql` today (the DBaaS viewer-user path).

    The console offers a managed/external choice from this, rather than
    from a hardcoded `kind === "Postgresql"`: with the literal, the next
    connector added by epic #3559 would open on a "Managed instance" tab
    that renders nothing."""

    catalog_kind: DataDockCatalogKind | None = None
