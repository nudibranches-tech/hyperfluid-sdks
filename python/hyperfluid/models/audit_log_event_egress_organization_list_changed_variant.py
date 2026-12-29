# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .egress_organization_list_changed_log import EgressOrganizationListChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventEgressOrganizationListChangedVariant(BaseModel):
    """The organization's egress list changed."""

    data: EgressOrganizationListChangedLog

    type: t.Literal["egress_organization_list_changed"] = (
        "egress_organization_list_changed"
    )
