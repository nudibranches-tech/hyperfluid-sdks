// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CrawlStateKind>))]
public readonly partial record struct CrawlStateKind(string Value) : IStringEnum<CrawlStateKind>
{
    /// <summary><c>not_requested</c></summary>
    public static CrawlStateKind NotRequested { get; } = new("not_requested");

    /// <summary><c>requested</c></summary>
    public static CrawlStateKind Requested { get; } = new("requested");

    /// <summary><c>captured</c></summary>
    public static CrawlStateKind Captured { get; } = new("captured");

    /// <summary><c>failed</c></summary>
    public static CrawlStateKind Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_requested" or "requested" or "captured" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_requested</c></summary>
        public const string NotRequested = "not_requested";

        /// <summary><c>requested</c></summary>
        public const string Requested = "requested";

        /// <summary><c>captured</c></summary>
        public const string Captured = "captured";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static CrawlStateKind IStringEnum<CrawlStateKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CrawlStateKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
