// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a proposal was read.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<OriginSource>))]
public readonly partial record struct OriginSource(string Value) : IStringEnum<OriginSource>
{
    /// <summary><c>file</c></summary>
    public static OriginSource File { get; } = new("file");

    /// <summary><c>template</c></summary>
    public static OriginSource Template { get; } = new("template");

    /// <summary><c>access</c></summary>
    public static OriginSource Access { get; } = new("access");

    /// <summary><c>crawl</c></summary>
    public static OriginSource Crawl { get; } = new("crawl");

    /// <summary><c>assistant</c></summary>
    public static OriginSource Assistant { get; } = new("assistant");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "file" or "template" or "access" or "crawl" or "assistant";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>file</c></summary>
        public const string File = "file";

        /// <summary><c>template</c></summary>
        public const string Template = "template";

        /// <summary><c>access</c></summary>
        public const string Access = "access";

        /// <summary><c>crawl</c></summary>
        public const string Crawl = "crawl";

        /// <summary><c>assistant</c></summary>
        public const string Assistant = "assistant";
    }

    static OriginSource IStringEnum<OriginSource>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator OriginSource(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
