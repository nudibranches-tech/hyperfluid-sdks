// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A batch or one async request.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LlmAsyncJobKind>))]
public readonly partial record struct LlmAsyncJobKind(string Value) : IStringEnum<LlmAsyncJobKind>
{
    /// <summary><c>batch</c></summary>
    public static LlmAsyncJobKind Batch { get; } = new("batch");

    /// <summary><c>request</c></summary>
    public static LlmAsyncJobKind Request { get; } = new("request");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "batch" or "request";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>batch</c></summary>
        public const string Batch = "batch";

        /// <summary><c>request</c></summary>
        public const string Request = "request";
    }

    static LlmAsyncJobKind IStringEnum<LlmAsyncJobKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LlmAsyncJobKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
