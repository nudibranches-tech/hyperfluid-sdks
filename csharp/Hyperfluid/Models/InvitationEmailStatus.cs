// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Outcome of the latest attempt to e-mail an invitation.
/// </summary>
/// <remarks>
/// Records *our* attempt only: <c>sent</c> means the SMTP relay accepted the
/// message, not that it reached the mailbox (bounces are not tracked).
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvitationEmailStatus>))]
public readonly partial record struct InvitationEmailStatus(string Value) : IStringEnum<InvitationEmailStatus>
{
    /// <summary><c>pending</c></summary>
    public static InvitationEmailStatus Pending { get; } = new("pending");

    /// <summary><c>sent</c></summary>
    public static InvitationEmailStatus Sent { get; } = new("sent");

    /// <summary><c>failed</c></summary>
    public static InvitationEmailStatus Failed { get; } = new("failed");

    /// <summary><c>not_configured</c></summary>
    public static InvitationEmailStatus NotConfigured { get; } = new("not_configured");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "sent" or "failed" or "not_configured";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>sent</c></summary>
        public const string Sent = "sent";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>not_configured</c></summary>
        public const string NotConfigured = "not_configured";
    }

    static InvitationEmailStatus IStringEnum<InvitationEmailStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvitationEmailStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
