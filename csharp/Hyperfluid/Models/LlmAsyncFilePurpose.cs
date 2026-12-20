// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>batch</c> for an upload, <c>batch_output</c> for a batch's output and error files.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LlmAsyncFilePurpose>))]
public readonly partial record struct LlmAsyncFilePurpose(string Value) : IStringEnum<LlmAsyncFilePurpose>
{
    /// <summary><c>batch</c></summary>
    public static LlmAsyncFilePurpose Batch { get; } = new("batch");

    /// <summary><c>batch_output</c></summary>
    public static LlmAsyncFilePurpose BatchOutput { get; } = new("batch_output");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "batch" or "batch_output";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>batch</c></summary>
        public const string Batch = "batch";

        /// <summary><c>batch_output</c></summary>
        public const string BatchOutput = "batch_output";
    }

    static LlmAsyncFilePurpose IStringEnum<LlmAsyncFilePurpose>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LlmAsyncFilePurpose(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
