// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A capability of a Bluewarp session. Increment 1 signs <c>view</c> and
/// <c>control</c>; the four channel grants are reserved and refused by the signer.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BluewarpGrant>))]
public readonly partial record struct BluewarpGrant(string Value) : IStringEnum<BluewarpGrant>
{
    /// <summary><c>view</c></summary>
    public static BluewarpGrant View { get; } = new("view");

    /// <summary><c>control</c></summary>
    public static BluewarpGrant Control { get; } = new("control");

    /// <summary><c>clipboard_to_host</c></summary>
    public static BluewarpGrant ClipboardToHost { get; } = new("clipboard_to_host");

    /// <summary><c>clipboard_from_host</c></summary>
    public static BluewarpGrant ClipboardFromHost { get; } = new("clipboard_from_host");

    /// <summary><c>file_to_host</c></summary>
    public static BluewarpGrant FileToHost { get; } = new("file_to_host");

    /// <summary><c>file_from_host</c></summary>
    public static BluewarpGrant FileFromHost { get; } = new("file_from_host");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "view"
                or "control"
                or "clipboard_to_host"
                or "clipboard_from_host"
                or "file_to_host"
                or "file_from_host";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>view</c></summary>
        public const string View = "view";

        /// <summary><c>control</c></summary>
        public const string Control = "control";

        /// <summary><c>clipboard_to_host</c></summary>
        public const string ClipboardToHost = "clipboard_to_host";

        /// <summary><c>clipboard_from_host</c></summary>
        public const string ClipboardFromHost = "clipboard_from_host";

        /// <summary><c>file_to_host</c></summary>
        public const string FileToHost = "file_to_host";

        /// <summary><c>file_from_host</c></summary>
        public const string FileFromHost = "file_from_host";
    }

    static BluewarpGrant IStringEnum<BluewarpGrant>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BluewarpGrant(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
