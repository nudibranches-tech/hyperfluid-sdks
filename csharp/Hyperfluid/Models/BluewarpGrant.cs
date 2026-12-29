// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A capability of a Bluewarp session (Bluewarp's grant names). <c>view</c>, <c>control</c> and the
/// clipboard, file, <c>audio_out</c>, <c>audio_in</c>, <c>display_resize</c> and drive grants can be given; <c>usb</c>
/// is listed and cannot be given yet.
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

    /// <summary><c>audio_out</c></summary>
    public static BluewarpGrant AudioOut { get; } = new("audio_out");

    /// <summary><c>audio_in</c></summary>
    public static BluewarpGrant AudioIn { get; } = new("audio_in");

    /// <summary><c>display_resize</c></summary>
    public static BluewarpGrant DisplayResize { get; } = new("display_resize");

    /// <summary><c>drive_to_host</c></summary>
    public static BluewarpGrant DriveToHost { get; } = new("drive_to_host");

    /// <summary><c>drive_from_host</c></summary>
    public static BluewarpGrant DriveFromHost { get; } = new("drive_from_host");

    /// <summary><c>usb</c></summary>
    public static BluewarpGrant Usb { get; } = new("usb");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "view"
                or "control"
                or "clipboard_to_host"
                or "clipboard_from_host"
                or "file_to_host"
                or "file_from_host"
                or "audio_out"
                or "audio_in"
                or "display_resize"
                or "drive_to_host"
                or "drive_from_host"
                or "usb";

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

        /// <summary><c>audio_out</c></summary>
        public const string AudioOut = "audio_out";

        /// <summary><c>audio_in</c></summary>
        public const string AudioIn = "audio_in";

        /// <summary><c>display_resize</c></summary>
        public const string DisplayResize = "display_resize";

        /// <summary><c>drive_to_host</c></summary>
        public const string DriveToHost = "drive_to_host";

        /// <summary><c>drive_from_host</c></summary>
        public const string DriveFromHost = "drive_from_host";

        /// <summary><c>usb</c></summary>
        public const string Usb = "usb";
    }

    static BluewarpGrant IStringEnum<BluewarpGrant>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BluewarpGrant(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
