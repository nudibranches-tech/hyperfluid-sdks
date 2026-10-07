// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which side of the boundary wrote a message. This — not a flag on the
/// request — is what the derived status transition reads.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MessageAuthorKind>))]
public readonly partial record struct MessageAuthorKind(string Value) : IStringEnum<MessageAuthorKind>
{
    /// <summary><c>org_user</c></summary>
    public static MessageAuthorKind OrgUser { get; } = new("org_user");

    /// <summary><c>platform_admin</c></summary>
    public static MessageAuthorKind PlatformAdmin { get; } = new("platform_admin");

    /// <summary><c>system</c></summary>
    public static MessageAuthorKind System { get; } = new("system");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "org_user" or "platform_admin" or "system";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>org_user</c></summary>
        public const string OrgUser = "org_user";

        /// <summary><c>platform_admin</c></summary>
        public const string PlatformAdmin = "platform_admin";

        /// <summary><c>system</c></summary>
        public const string System = "system";
    }

    static MessageAuthorKind IStringEnum<MessageAuthorKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MessageAuthorKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
