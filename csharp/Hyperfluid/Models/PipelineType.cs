// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PipelineType>))]
public readonly partial record struct PipelineType(string Value) : IStringEnum<PipelineType>
{
    /// <summary><c>Markitdown</c></summary>
    public static PipelineType Markitdown { get; } = new("Markitdown");

    /// <summary><c>HephaistosPdfeed</c></summary>
    public static PipelineType HephaistosPdfeed { get; } = new("HephaistosPdfeed");

    /// <summary><c>Labelizer</c></summary>
    public static PipelineType Labelizer { get; } = new("Labelizer");

    /// <summary><c>FileRouter</c></summary>
    public static PipelineType FileRouter { get; } = new("FileRouter");

    /// <summary><c>Copy</c></summary>
    public static PipelineType Copy { get; } = new("Copy");

    /// <summary><c>FileSorter</c></summary>
    public static PipelineType FileSorter { get; } = new("FileSorter");

    /// <summary><c>PageSplitter</c></summary>
    public static PipelineType PageSplitter { get; } = new("PageSplitter");

    /// <summary><c>Omnifeed</c></summary>
    public static PipelineType Omnifeed { get; } = new("Omnifeed");

    /// <summary><c>ContextEnricher</c></summary>
    public static PipelineType ContextEnricher { get; } = new("ContextEnricher");

    /// <summary><c>OpenData</c></summary>
    public static PipelineType OpenData { get; } = new("OpenData");

    /// <summary><c>GDriveConnector</c></summary>
    public static PipelineType GDriveConnector { get; } = new("GDriveConnector");

    /// <summary><c>InboundEmail</c></summary>
    public static PipelineType InboundEmail { get; } = new("InboundEmail");

    /// <summary><c>SharePointConnector</c></summary>
    public static PipelineType SharePointConnector { get; } = new("SharePointConnector");

    /// <summary><c>DecisionScan</c></summary>
    public static PipelineType DecisionScan { get; } = new("DecisionScan");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "Markitdown"
                or "HephaistosPdfeed"
                or "Labelizer"
                or "FileRouter"
                or "Copy"
                or "FileSorter"
                or "PageSplitter"
                or "Omnifeed"
                or "ContextEnricher"
                or "OpenData"
                or "GDriveConnector"
                or "InboundEmail"
                or "SharePointConnector"
                or "DecisionScan";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Markitdown</c></summary>
        public const string Markitdown = "Markitdown";

        /// <summary><c>HephaistosPdfeed</c></summary>
        public const string HephaistosPdfeed = "HephaistosPdfeed";

        /// <summary><c>Labelizer</c></summary>
        public const string Labelizer = "Labelizer";

        /// <summary><c>FileRouter</c></summary>
        public const string FileRouter = "FileRouter";

        /// <summary><c>Copy</c></summary>
        public const string Copy = "Copy";

        /// <summary><c>FileSorter</c></summary>
        public const string FileSorter = "FileSorter";

        /// <summary><c>PageSplitter</c></summary>
        public const string PageSplitter = "PageSplitter";

        /// <summary><c>Omnifeed</c></summary>
        public const string Omnifeed = "Omnifeed";

        /// <summary><c>ContextEnricher</c></summary>
        public const string ContextEnricher = "ContextEnricher";

        /// <summary><c>OpenData</c></summary>
        public const string OpenData = "OpenData";

        /// <summary><c>GDriveConnector</c></summary>
        public const string GDriveConnector = "GDriveConnector";

        /// <summary><c>InboundEmail</c></summary>
        public const string InboundEmail = "InboundEmail";

        /// <summary><c>SharePointConnector</c></summary>
        public const string SharePointConnector = "SharePointConnector";

        /// <summary><c>DecisionScan</c></summary>
        public const string DecisionScan = "DecisionScan";
    }

    static PipelineType IStringEnum<PipelineType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PipelineType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
