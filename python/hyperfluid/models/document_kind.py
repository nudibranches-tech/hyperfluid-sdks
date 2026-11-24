# this file is @generated
import typing as t

from ..serialization import StrEnum


class DocumentKind(StrEnum):
    """`red_team_run_documents.kind`."""

    REPORT = "report"
    FINDINGS_DETAIL = "findings_detail"
    NEEDS_VALIDATION = "needs_validation"
    ARCHITECTURE = "architecture"
    FINDINGS_RAW = "findings_raw"
    COVERAGE_LEDGER_RAW = "coverage_ledger_raw"
    RUN_METADATA_RAW = "run_metadata_raw"


DocumentKindLiteral: t.TypeAlias = t.Literal[
    "report",
    "findings_detail",
    "needs_validation",
    "architecture",
    "findings_raw",
    "coverage_ledger_raw",
    "run_metadata_raw",
]
"""The values of :class:`DocumentKind`, which arguments take as plain strings too."""
