// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The protocol an object-storage gateway decision was served over: <c>sftp</c> for the SFTP
/// front, <c>s3</c> for the S3 API (whose records carry no <c>protocol</c> at all).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AuditLogProtocol>))]
public readonly partial record struct AuditLogProtocol(string Value) : IStringEnum<AuditLogProtocol>
{
    /// <summary><c>s3</c></summary>
    public static AuditLogProtocol S3 { get; } = new("s3");

    /// <summary><c>sftp</c></summary>
    public static AuditLogProtocol Sftp { get; } = new("sftp");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "s3" or "sftp";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>s3</c></summary>
        public const string S3 = "s3";

        /// <summary><c>sftp</c></summary>
        public const string Sftp = "sftp";
    }

    static AuditLogProtocol IStringEnum<AuditLogProtocol>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AuditLogProtocol(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
