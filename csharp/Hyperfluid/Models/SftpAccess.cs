// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an account's login may do in its home. Stored as text, and mapped to
/// bucket grants by the extension (<c>hf_console_sftp::domain::access_grants</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SftpAccess>))]
public readonly partial record struct SftpAccess(string Value) : IStringEnum<SftpAccess>
{
    /// <summary><c>upload_only</c></summary>
    public static SftpAccess UploadOnly { get; } = new("upload_only");

    /// <summary><c>read_only</c></summary>
    public static SftpAccess ReadOnly { get; } = new("read_only");

    /// <summary><c>read_write</c></summary>
    public static SftpAccess ReadWrite { get; } = new("read_write");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "upload_only" or "read_only" or "read_write";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>upload_only</c></summary>
        public const string UploadOnly = "upload_only";

        /// <summary><c>read_only</c></summary>
        public const string ReadOnly = "read_only";

        /// <summary><c>read_write</c></summary>
        public const string ReadWrite = "read_write";
    }

    static SftpAccess IStringEnum<SftpAccess>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SftpAccess(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
