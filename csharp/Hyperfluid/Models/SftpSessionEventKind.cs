// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The connection-level event kinds of the SFTP front (s0 ADR-014 D13).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SftpSessionEventKind>))]
public readonly partial record struct SftpSessionEventKind(string Value) : IStringEnum<SftpSessionEventKind>
{
    /// <summary><c>preauth_rejected</c></summary>
    public static SftpSessionEventKind PreauthRejected { get; } = new("preauth_rejected");

    /// <summary><c>auth_failed</c></summary>
    public static SftpSessionEventKind AuthFailed { get; } = new("auth_failed");

    /// <summary><c>banned</c></summary>
    public static SftpSessionEventKind Banned { get; } = new("banned");

    /// <summary><c>auth_succeeded</c></summary>
    public static SftpSessionEventKind AuthSucceeded { get; } = new("auth_succeeded");

    /// <summary><c>disconnected</c></summary>
    public static SftpSessionEventKind Disconnected { get; } = new("disconnected");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "preauth_rejected" or "auth_failed" or "banned" or "auth_succeeded" or "disconnected";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>preauth_rejected</c></summary>
        public const string PreauthRejected = "preauth_rejected";

        /// <summary><c>auth_failed</c></summary>
        public const string AuthFailed = "auth_failed";

        /// <summary><c>banned</c></summary>
        public const string Banned = "banned";

        /// <summary><c>auth_succeeded</c></summary>
        public const string AuthSucceeded = "auth_succeeded";

        /// <summary><c>disconnected</c></summary>
        public const string Disconnected = "disconnected";
    }

    static SftpSessionEventKind IStringEnum<SftpSessionEventKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SftpSessionEventKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
