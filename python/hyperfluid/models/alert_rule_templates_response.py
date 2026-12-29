# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .alert_rule_template_dto import AlertRuleTemplateDto


@dataclasses.dataclass(kw_only=True)
class AlertRuleTemplatesResponse(BaseModel):
    """The `AlertRuleTemplatesResponse` object."""

    templates: list[AlertRuleTemplateDto]
