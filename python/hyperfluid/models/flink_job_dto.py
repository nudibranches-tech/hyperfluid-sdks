# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_jar_dto import FlinkJarDto, FlinkJarDtoParam
    from .flink_sql_dto import FlinkSqlDto, FlinkSqlDtoParam
    from .flink_upgrade_mode_dto import FlinkUpgradeModeDto, FlinkUpgradeModeDtoLiteral


@dataclasses.dataclass(kw_only=True)
class FlinkJobDto(BaseModel):
    """The job of an `application` deployment: exactly one of `jar` and `sql`."""

    parallelism: int

    allow_non_restored_state: bool | None = None

    jar: FlinkJarDto | None = None

    sql: FlinkSqlDto | None = None

    upgrade_mode: FlinkUpgradeModeDto | None = None


class _FlinkJobDtoParamRequired(t.TypedDict):
    parallelism: int


class FlinkJobDtoParam(_FlinkJobDtoParamRequired, total=False):
    """The JSON of :class:`FlinkJobDto` as a dict, keyed by its JSON names: methods take either."""

    allow_non_restored_state: bool | None

    jar: FlinkJarDto | FlinkJarDtoParam | None

    sql: FlinkSqlDto | FlinkSqlDtoParam | None

    upgrade_mode: FlinkUpgradeModeDto | FlinkUpgradeModeDtoLiteral | None
