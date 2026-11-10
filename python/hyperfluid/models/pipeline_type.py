# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineType(StrEnum):
    """The values of `PipelineType`; others are kept as received."""

    MARKITDOWN = "Markitdown"
    HEPHAISTOS_PDFEED = "HephaistosPdfeed"
    LABELIZER = "Labelizer"
    FILE_ROUTER = "FileRouter"
    COPY = "Copy"
    FILE_SORTER = "FileSorter"
    PAGE_SPLITTER = "PageSplitter"
    OMNIFEED = "Omnifeed"
    CONTEXT_ENRICHER = "ContextEnricher"
    OPEN_DATA = "OpenData"
    G_DRIVE_CONNECTOR = "GDriveConnector"
    INBOUND_EMAIL = "InboundEmail"
    SHARE_POINT_CONNECTOR = "SharePointConnector"
    DECISION_SCAN = "DecisionScan"


PipelineTypeLiteral: t.TypeAlias = t.Literal[
    "Markitdown",
    "HephaistosPdfeed",
    "Labelizer",
    "FileRouter",
    "Copy",
    "FileSorter",
    "PageSplitter",
    "Omnifeed",
    "ContextEnricher",
    "OpenData",
    "GDriveConnector",
    "InboundEmail",
    "SharePointConnector",
    "DecisionScan",
]
"""The values of :class:`PipelineType`, which arguments take as plain strings too."""
