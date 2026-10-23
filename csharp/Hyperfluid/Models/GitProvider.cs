// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Git hosting provider of an image source.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<GitProvider>))]
public readonly partial record struct GitProvider(string Value) : IStringEnum<GitProvider>
{
    /// <summary><c>github</c></summary>
    public static GitProvider Github { get; } = new("github");

    /// <summary><c>gitlab</c></summary>
    public static GitProvider Gitlab { get; } = new("gitlab");

    /// <summary><c>forgejo</c></summary>
    public static GitProvider Forgejo { get; } = new("forgejo");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "github" or "gitlab" or "forgejo";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>github</c></summary>
        public const string Github = "github";

        /// <summary><c>gitlab</c></summary>
        public const string Gitlab = "gitlab";

        /// <summary><c>forgejo</c></summary>
        public const string Forgejo = "forgejo";
    }

    static GitProvider IStringEnum<GitProvider>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator GitProvider(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
