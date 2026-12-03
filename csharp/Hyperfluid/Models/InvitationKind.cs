// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What accepting an invitation does to its organization.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvitationKind>))]
public readonly partial record struct InvitationKind(string Value) : IStringEnum<InvitationKind>
{
    /// <summary><c>member</c></summary>
    public static InvitationKind Member { get; } = new("member");

    /// <summary><c>owner</c></summary>
    public static InvitationKind Owner { get; } = new("owner");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "member" or "owner";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>member</c></summary>
        public const string Member = "member";

        /// <summary><c>owner</c></summary>
        public const string Owner = "owner";
    }

    static InvitationKind IStringEnum<InvitationKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvitationKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
