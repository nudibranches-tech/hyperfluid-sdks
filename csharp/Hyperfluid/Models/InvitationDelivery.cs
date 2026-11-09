// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How an invitation's token reaches the invitee.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvitationDelivery>))]
public readonly partial record struct InvitationDelivery(string Value) : IStringEnum<InvitationDelivery>
{
    /// <summary><c>email</c></summary>
    public static InvitationDelivery Email { get; } = new("email");

    /// <summary><c>link</c></summary>
    public static InvitationDelivery Link { get; } = new("link");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "email" or "link";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>email</c></summary>
        public const string Email = "email";

        /// <summary><c>link</c></summary>
        public const string Link = "link";
    }

    static InvitationDelivery IStringEnum<InvitationDelivery>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvitationDelivery(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
