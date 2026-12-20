// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// State of a file row.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LlmAsyncFileState>))]
public readonly partial record struct LlmAsyncFileState(string Value) : IStringEnum<LlmAsyncFileState>
{
    /// <summary><c>uploading</c></summary>
    public static LlmAsyncFileState Uploading { get; } = new("uploading");

    /// <summary><c>uploaded</c></summary>
    public static LlmAsyncFileState Uploaded { get; } = new("uploaded");

    /// <summary><c>deleted</c></summary>
    public static LlmAsyncFileState Deleted { get; } = new("deleted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "uploading" or "uploaded" or "deleted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>uploading</c></summary>
        public const string Uploading = "uploading";

        /// <summary><c>uploaded</c></summary>
        public const string Uploaded = "uploaded";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";
    }

    static LlmAsyncFileState IStringEnum<LlmAsyncFileState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LlmAsyncFileState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
