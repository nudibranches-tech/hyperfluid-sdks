// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AtlasStatus>))]
public readonly partial record struct AtlasStatus(string Value) : IStringEnum<AtlasStatus>
{
    /// <summary><c>draft</c></summary>
    public static AtlasStatus Draft { get; } = new("draft");

    /// <summary><c>published</c></summary>
    public static AtlasStatus Published { get; } = new("published");

    /// <summary><c>in_progress</c></summary>
    public static AtlasStatus InProgress { get; } = new("in_progress");

    /// <summary><c>completed</c></summary>
    public static AtlasStatus Completed { get; } = new("completed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "draft" or "published" or "in_progress" or "completed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>draft</c></summary>
        public const string Draft = "draft";

        /// <summary><c>published</c></summary>
        public const string Published = "published";

        /// <summary><c>in_progress</c></summary>
        public const string InProgress = "in_progress";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";
    }

    static AtlasStatus IStringEnum<AtlasStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AtlasStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
