// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a rewrite does to the tags it names.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TagRewriteAction>))]
public readonly partial record struct TagRewriteAction(string Value) : IStringEnum<TagRewriteAction>
{
    /// <summary><c>rename</c></summary>
    public static TagRewriteAction Rename { get; } = new("rename");

    /// <summary><c>merge</c></summary>
    public static TagRewriteAction Merge { get; } = new("merge");

    /// <summary><c>delete</c></summary>
    public static TagRewriteAction Delete { get; } = new("delete");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "rename" or "merge" or "delete";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>rename</c></summary>
        public const string Rename = "rename";

        /// <summary><c>merge</c></summary>
        public const string Merge = "merge";

        /// <summary><c>delete</c></summary>
        public const string Delete = "delete";
    }

    static TagRewriteAction IStringEnum<TagRewriteAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TagRewriteAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
