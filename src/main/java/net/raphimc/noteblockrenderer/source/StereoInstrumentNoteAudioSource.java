/*
 * This file is part of NoteBlockRenderer - https://github.com/RaphiMC/NoteBlockRenderer
 * Copyright (C) 2024-2027 RK_01/RaphiMC and contributors
 *
 * SPDX-License-Identifier: LGPL-3.0-or-later
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package net.raphimc.noteblockrenderer.source;

import net.raphimc.audiomixer.processor.dynamics.GainProcessor;
import net.raphimc.audiomixer.processor.spatial.GainPanProcessor;
import net.raphimc.audiomixer.processor.spatial.PanProcessor;
import net.raphimc.audiomixer.resampler.Resampler;
import net.raphimc.audiomixer.util.buffer.AudioBuffer;
import net.raphimc.noteblocklib.model.note.Note;

public final class StereoInstrumentNoteAudioSource extends NoteAudioSource {

    public StereoInstrumentNoteAudioSource(final AudioBuffer buffer, final Note note, final Resampler resampler) {
        super(buffer, note, resampler);
        this.pitch().set(note.getPitch());
        if (note.getPanning() != 0F && note.getVolume() != 1F) {
            this.processors().add(new GainPanProcessor(note.getVolume(), note.getPanning()));
        } else if (note.getVolume() != 1F) {
            this.processors().add(new GainProcessor(note.getVolume()));
        } else if (note.getPanning() != 0F) {
            this.processors().add(new PanProcessor(note.getPanning()));
        }
    }

}
