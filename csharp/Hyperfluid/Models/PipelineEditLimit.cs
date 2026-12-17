// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a pipeline can only be rescheduled.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PipelineEditLimit>))]
public readonly partial record struct PipelineEditLimit(string Value) : IStringEnum<PipelineEditLimit>
{
    /// <summary><c>file_router</c></summary>
    public static PipelineEditLimit FileRouter { get; } = new("file_router");

    /// <summary><c>import_api_copy</c></summary>
    public static PipelineEditLimit ImportApiCopy { get; } = new("import_api_copy");

    /// <summary><c>unrecognized_definition</c></summary>
    public static PipelineEditLimit UnrecognizedDefinition { get; } = new("unrecognized_definition");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "file_router" or "import_api_copy" or "unrecognized_definition";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>file_router</c></summary>
        public const string FileRouter = "file_router";

        /// <summary><c>import_api_copy</c></summary>
        public const string ImportApiCopy = "import_api_copy";

        /// <summary><c>unrecognized_definition</c></summary>
        public const string UnrecognizedDefinition = "unrecognized_definition";
    }

    static PipelineEditLimit IStringEnum<PipelineEditLimit>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PipelineEditLimit(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
