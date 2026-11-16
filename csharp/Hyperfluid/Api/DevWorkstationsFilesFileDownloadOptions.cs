// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsFilesFileApi.DownloadAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record DevWorkstationsFilesFileDownloadOptions
{
    /// <summary>
    /// Repo-relative path of the file or folder.
    /// </summary>
    public required string Path { get; init; }

    /// <summary>
    /// Clone directory <c>path</c> is relative to. Absent = the primary repository.
    /// </summary>
    public string? Repo { get; init; }
}
