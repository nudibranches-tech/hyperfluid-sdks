// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a row asks for. The three kinds of the Inbox's filters, and <c>act</c> for every other step a
/// person takes (Submit, Put on Staging, Put live…).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InboxKind>))]
public readonly partial record struct InboxKind(string Value) : IStringEnum<InboxKind>
{
    /// <summary><c>approve</c></summary>
    public static InboxKind Approve { get; } = new("approve");

    /// <summary><c>approve_version</c></summary>
    public static InboxKind ApproveVersion { get; } = new("approve_version");

    /// <summary><c>sign_off</c></summary>
    public static InboxKind SignOff { get; } = new("sign_off");

    /// <summary><c>failing</c></summary>
    public static InboxKind Failing { get; } = new("failing");

    /// <summary><c>act</c></summary>
    public static InboxKind Act { get; } = new("act");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "approve" or "approve_version" or "sign_off" or "failing" or "act";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>approve</c></summary>
        public const string Approve = "approve";

        /// <summary><c>approve_version</c></summary>
        public const string ApproveVersion = "approve_version";

        /// <summary><c>sign_off</c></summary>
        public const string SignOff = "sign_off";

        /// <summary><c>failing</c></summary>
        public const string Failing = "failing";

        /// <summary><c>act</c></summary>
        public const string Act = "act";
    }

    static InboxKind IStringEnum<InboxKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InboxKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
