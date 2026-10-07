// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether a discovered target is a GitHub organization or a user account.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<GithubConnectionTargetKind>))]
public readonly partial record struct GithubConnectionTargetKind(string Value) : IStringEnum<GithubConnectionTargetKind>
{
    /// <summary><c>organization</c></summary>
    public static GithubConnectionTargetKind Organization { get; } = new("organization");

    /// <summary><c>user</c></summary>
    public static GithubConnectionTargetKind User { get; } = new("user");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "organization" or "user";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>user</c></summary>
        public const string User = "user";
    }

    static GithubConnectionTargetKind IStringEnum<GithubConnectionTargetKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator GithubConnectionTargetKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
